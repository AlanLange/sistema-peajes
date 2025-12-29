package com.example.obligatorioDDA;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.obligatorioDDA.Dominio.Administrador;
import com.example.obligatorioDDA.Dominio.AsignacionBonificacion;
import com.example.obligatorioDDA.Dominio.Bonificacion;
import com.example.obligatorioDDA.Dominio.BonificacionNula;
import com.example.obligatorioDDA.Dominio.CategoriaVehiculo;
import com.example.obligatorioDDA.Dominio.Deshabilitado;
import com.example.obligatorioDDA.Dominio.EstadoPropietario;
import com.example.obligatorioDDA.Dominio.Exonerado;
import com.example.obligatorioDDA.Dominio.Frecuente;
import com.example.obligatorioDDA.Dominio.Habilitado;
import com.example.obligatorioDDA.Dominio.Notificacion;
import com.example.obligatorioDDA.Dominio.Penalizado;
import com.example.obligatorioDDA.Dominio.Propietario;
import com.example.obligatorioDDA.Dominio.Puesto;
import com.example.obligatorioDDA.Dominio.Suspendido;
import com.example.obligatorioDDA.Dominio.Tarifa;
import com.example.obligatorioDDA.Dominio.Trabajador;
import com.example.obligatorioDDA.Dominio.Transito;
import com.example.obligatorioDDA.Dominio.Usuario;
import com.example.obligatorioDDA.Dominio.Vehiculo;

public class DatosDePrueba {

    // =============== CATEGORÍAS COMPARTIDAS (una sola instancia por tipo) ===============
    private static final CategoriaVehiculo CAT_CAMION  = new CategoriaVehiculo("Camion");
    private static final CategoriaVehiculo CAT_AUTO    = new CategoriaVehiculo("Auto");
    private static final CategoriaVehiculo CAT_MOTO    = new CategoriaVehiculo("Moto");
    private static final CategoriaVehiculo CAT_OMNIBUS = new CategoriaVehiculo("Omnibus");

    // =============== CACHES ===============
    private static List<Propietario> propietarios;
    private static List<Administrador> administradores;
    private static List<Usuario> usuarios;
    private static List<EstadoPropietario> estados;
    private static List<Puesto> puestos;
    private static List<Bonificacion> bonificaciones;

    // ================== PUESTOS Y TARIFAS ==================

    public static List<Puesto> cargarPuestos() {
        if (puestos != null) {
            return puestos;
        }

        puestos = new ArrayList<>();

        Puesto p1 = new Puesto("Puesto 1", "Peaje Pando");
        Puesto p2 = new Puesto("Puesto 2", "Peaje Solis");
        Puesto p3 = new Puesto("Puesto 3", "Peaje Colonia");

        // Usamos LAS MISMAS instancias de categorías
        Tarifa tarifaCamion  = new Tarifa(200, CAT_CAMION);
        Tarifa tarifaAuto    = new Tarifa(400, CAT_AUTO);
        Tarifa tarifaMoto    = new Tarifa(300, CAT_MOTO);
        Tarifa tarifaOmnibus = new Tarifa(500, CAT_OMNIBUS);

        // Asigno tarifas a puestos (puede repetirse la categoría en varios puestos)
        p1.agregarTarifa(tarifaMoto);
        p1.agregarTarifa(tarifaOmnibus);
        p1.agregarTarifa(tarifaCamion);

        // 🔴 ANTES p2 NO tenía tarifa para CAMION → ahora sí
        p2.agregarTarifa(tarifaOmnibus);
        p2.agregarTarifa(tarifaAuto);
        p2.agregarTarifa(tarifaCamion);   // ← importante para el tránsito t3

        p3.agregarTarifa(tarifaCamion);
        p3.agregarTarifa(tarifaMoto);

        puestos.add(p1);
        puestos.add(p2);
        puestos.add(p3);

        return puestos;
    }

    // ================== PROPIETARIOS / VEHÍCULOS / TRÁNSITOS ==================

    public static List<Propietario> cargarPropietarios() {
        if (propietarios != null) {
            return propietarios;
        }

        propietarios = new ArrayList<>();

        // Reutilizamos los mismos PUESTOS que usa todo el sistema
        List<Puesto> listaPuestos = cargarPuestos();
        Puesto puesto1 = listaPuestos.get(0); // Peaje Pando
        Puesto puesto2 = listaPuestos.get(1); // Peaje Solis
        // Puesto puesto3 = listaPuestos.get(2); // Peaje Colonia (si lo necesitás después)

        // ---------- Propietario 1: habilitado, con vehículos AAA y AAB ----------
        Propietario p1 = new Propietario(
                "23456789",
                "Usuario Propietario",
                "prop.123",
                500,    // saldo actual
                2000,   // saldo mínimo de alerta
                new Habilitado()
        );

        // Vehículos con categorías COMPARTIDAS
        Vehiculo v1 = new Vehiculo("AAA", "Ferrari", "Rojo", CAT_CAMION);
        Vehiculo v3 = new Vehiculo("AAB", "Camaro", "Azul", CAT_CAMION);

        p1.agregarVehiculo(v1);
        p1.agregarVehiculo(v3);

        // Bonificación EXONERADO para PUESTO 1
        Exonerado exonerado = new Exonerado();
        AsignacionBonificacion as1 = new AsignacionBonificacion(puesto1, exonerado);
        p1.agregarBonificacion(as1);

        // Tarifa que corresponde a CAMION en PUESTO 1
        Tarifa tarifaCamionP1 = puesto1.tarifaPara(CAT_CAMION);

        // Tránsito 1: vehículo AAA, hoy, en Puesto 1
        Transito t1 = new Transito(
                puesto1,
                v1,
                tarifaCamionP1,
                p1,
                exonerado.getNombre(),
                LocalDateTime.now()
        );
        t1.setBonificacionAplicadaNombre(exonerado.getNombre());
        t1.setMontoBonificacion(
                tarifaCamionP1 != null ? tarifaCamionP1.getMonto() : 200
        );
        t1.setMontoPagado(0);

        v1.agregarTransito(t1);
        p1.agregarTransito(t1);

        // Tránsito 3: vehículo AAB, mañana 10:30, en Puesto 2
        LocalDateTime maniana1030 = LocalDateTime.now()
                .plusDays(1)
                .withHour(10)
                .withMinute(30)
                .withSecond(0)
                .withNano(0);

        // Ahora PUESTO 2 SÍ tiene tarifa para CAMION
        Tarifa tarifaCamionP2 = puesto2.tarifaPara(CAT_CAMION);

        Transito t3 = new Transito(
                puesto2,
                v3,
                tarifaCamionP2,
                p1,
                exonerado.getNombre(),
                maniana1030
        );
        t3.setBonificacionAplicadaNombre(exonerado.getNombre());
        t3.setMontoBonificacion(
                tarifaCamionP2 != null ? tarifaCamionP2.getMonto() : 300
        );
        t3.setMontoPagado(0);

        v3.agregarTransito(t3);
        p1.agregarTransito(t3);

        p1.agregarNotificacion(new Notificacion("Esta es una notificacion", LocalDateTime.now()));

        // ---------- Propietario 2: deshabilitado, con vehículo BBB ----------
        Propietario p2 = new Propietario(
                "12345678",
                "Maria",
                "maria123",
                150,    // saldo actual
                1500,   // saldo mínimo de alerta
                new Deshabilitado()
        );

        Vehiculo v2 = new Vehiculo("BBB", "Ferrari", "Rojo", CAT_AUTO);
        p2.agregarVehiculo(v2);

        Tarifa tarifaAutoP2 = puesto2.tarifaPara(CAT_AUTO);

        Exonerado exonerado2 = new Exonerado();
        AsignacionBonificacion as2 = new AsignacionBonificacion(puesto2, exonerado2);
        p2.agregarBonificacion(as2);

        Transito t2 = new Transito(
                puesto2,
                v2,
                tarifaAutoP2,
                p2,
                exonerado2.getNombre(),
                LocalDateTime.now()
        );
        t2.setBonificacionAplicadaNombre(exonerado2.getNombre());
        t2.setMontoBonificacion(
                tarifaAutoP2 != null ? tarifaAutoP2.getMonto() : 400
        );
        t2.setMontoPagado(0);

        v2.agregarTransito(t2);
        p2.agregarTransito(t2);

        p2.agregarNotificacion(new Notificacion("Esta es una notificacion", LocalDateTime.now()));

        // Agrego los propietarios a la lista
        propietarios.add(p1);
        propietarios.add(p2);

        return propietarios;
    }

    // ================== ADMINISTRADORES ==================

    public static List<Administrador> cargarAdministradores() {
        if (administradores != null) {
            return administradores;
        }

        administradores = new ArrayList<>();
        Administrador a1 = new Administrador("87654321", "Admin", "admin123");
        Administrador a2 = new Administrador("12345678", "Usuario Administrador", "admin.123");

        administradores.add(a1);
        administradores.add(a2);

        return administradores;
    }

    // ================== USUARIOS (PROP + ADMIN) ==================

    public static List<Usuario> cargarUsuarios() {
        if (usuarios != null) {
            return usuarios;
        }

        usuarios = new ArrayList<>();
        usuarios.addAll(cargarPropietarios());
        usuarios.addAll(cargarAdministradores());

        return usuarios;
    }

    // ================== ESTADOS DEL PROPIETARIO ==================

    public static List<EstadoPropietario> cargarEstados() {
        if (estados != null) {
            return estados;
        }

        estados = new ArrayList<>();
        estados.add(new Habilitado());
        estados.add(new Deshabilitado());
        estados.add(new Penalizado());
        estados.add(new Suspendido());
        return estados;
    }

    // ================== BONIFICACIONES ==================

    public static List<Bonificacion> cargarBonificaciones() {
        if (bonificaciones != null) {
            return bonificaciones;
        }

        bonificaciones = new ArrayList<>();

        Exonerado exonerado = new Exonerado();
        Frecuente frecuente = new Frecuente();
        Trabajador trabajador = new Trabajador();
        BonificacionNula bonificacionNula = new BonificacionNula();

        bonificaciones.add(exonerado);
        bonificaciones.add(frecuente);
        bonificaciones.add(trabajador);
        bonificaciones.add(bonificacionNula);

        return bonificaciones;
    }
}
