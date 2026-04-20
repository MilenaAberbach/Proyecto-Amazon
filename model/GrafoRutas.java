package model;

import java.util.*;

// Implementación de Grafo para rutas de envío entre ciudades
public class GrafoRutas {
    
    // Clase interna para representar una arista con peso (distancia/costo)
    private static class Arista {
        String destino;
        double peso;
        
        public Arista(String destino, double peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }
    
    // Mapa de adyacencia: cada ciudad tiene una lista de ciudades vecinas con sus distancias
    private Map<String, List<Arista>> grafo;
    
    public GrafoRutas() {
        this.grafo = new HashMap<>();
    }
    
    // Agregar una ciudad al grafo
    public void agregarCiudad(String ciudad) {
        grafo.putIfAbsent(ciudad, new ArrayList<>());
    }
    
    // Agregar una ruta bidireccional entre dos ciudades con su distancia
    public void agregarRuta(String origen, String destino, double distancia) {
        grafo.putIfAbsent(origen, new ArrayList<>());
        grafo.putIfAbsent(destino, new ArrayList<>());
        
        grafo.get(origen).add(new Arista(destino, distancia));
        grafo.get(destino).add(new Arista(origen, distancia));
    }
    
    // Buscar la ruta más corta usando el algoritmo de Dijkstra
    public List<String> rutaMasCorta(String origen, String destino) {
        Map<String, Double> distancias = new HashMap<>();
        Map<String, String> anteriores = new HashMap<>();
        PriorityQueue<String> cola = new PriorityQueue<>(
            Comparator.comparingDouble(distancias::get)
        );
        
        // Inicializar distancias
        for (String ciudad : grafo.keySet()) {
            distancias.put(ciudad, Double.MAX_VALUE);
        }
        distancias.put(origen, 0.0);
        cola.add(origen);
        
        while (!cola.isEmpty()) {
            String actual = cola.poll();
            
            if (actual.equals(destino)) {
                break;
            }
            
            if (grafo.get(actual) != null) {
                for (Arista arista : grafo.get(actual)) {
                    double nuevaDistancia = distancias.get(actual) + arista.peso;
                    
                    if (nuevaDistancia < distancias.get(arista.destino)) {
                        distancias.put(arista.destino, nuevaDistancia);
                        anteriores.put(arista.destino, actual);
                        cola.remove(arista.destino);
                        cola.add(arista.destino);
                    }
                }
            }
        }
        
        // Reconstruir el camino
        List<String> ruta = new ArrayList<>();
        String actual = destino;
        
        while (actual != null) {
            ruta.add(0, actual);
            actual = anteriores.get(actual);
        }
        
        if (ruta.get(0).equals(origen)) {
            return ruta;
        } else {
            return new ArrayList<>(); // No hay ruta
        }
    }
    
    // Calcular el costo total de una ruta
    public double calcularCostoRuta(List<String> ruta) {
        double costoTotal = 0.0;
        
        for (int i = 0; i < ruta.size() - 1; i++) {
            String origen = ruta.get(i);
            String destino = ruta.get(i + 1);
            
            for (Arista arista : grafo.get(origen)) {
                if (arista.destino.equals(destino)) {
                    costoTotal += arista.peso;
                    break;
                }
            }
        }
        
        return costoTotal;
    }
    
    // Obtener todas las ciudades conectadas (para mostrar disponibilidad)
    public Set<String> obtenerCiudadesDisponibles() {
        return grafo.keySet();
    }
    
    // Verificar si existe conexión entre dos ciudades
    public boolean existeConexion(String origen, String destino) {
        if (!grafo.containsKey(origen)) {
            return false;
        }
        
        for (Arista arista : grafo.get(origen)) {
            if (arista.destino.equals(destino)) {
                return true;
            }
        }
        
        return false;
    }
    
    // Mostrar todas las rutas desde una ciudad
    public void mostrarRutasDesde(String ciudad) {
        if (!grafo.containsKey(ciudad)) {
            System.out.println("Ciudad no encontrada");
            return;
        }
        
        System.out.println("Rutas desde " + ciudad + ":");
        for (Arista arista : grafo.get(ciudad)) {
            System.out.println("  -> " + arista.destino + " (distancia: " + arista.peso + " km)");
        }
    }
    
    // Obtener ciudades vecinas de una ciudad
    public List<String> obtenerCiudadesVecinas(String ciudad) {
        List<String> vecinas = new ArrayList<>();
        if (grafo.containsKey(ciudad)) {
            for (Arista arista : grafo.get(ciudad)) {
                vecinas.add(arista.destino);
            }
        }
        return vecinas;
    }
}