/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.diccionariotarea;

/**
 *
 * @author USER
 */
import java.util.HashMap;

public class DiccionarioTarea {
    public static void main(String[] args) {
        // 1. Crear un Diccionario (HashMap en Java)
        HashMap<String, String> informacion_personal = new HashMap<>();
        informacion_personal.put("nombre", "Carlos Perez");
        informacion_personal.put("edad", "28");
        informacion_personal.put("ciudad", "Quito");
        informacion_personal.put("profesion", "Ingeniero");

        // Imprimir diccionario inicial
        System.out.println("Diccionario inicial: " + informacion_personal);

        // 2. Acceder y Modificar Valores
        // Cambiar la ciudad
        informacion_personal.put("ciudad", "Guayaquil");

        // Agregar profesión (si ya existe se actualiza)
        informacion_personal.put("profesion", "Desarrollador de Software");

        // 3. Verificar existencia de claves
        if (!informacion_personal.containsKey("telefono")) {
            informacion_personal.put("telefono", "0912343311"); // número ficticio
        }

        // 4. Eliminar una clave (edad)
        informacion_personal.remove("edad");

        // 5. Imprimir el diccionario final
        System.out.println("Diccionario final: " + informacion_personal);
    }
}
