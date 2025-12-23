package ar.edu.utn.isi.boardgames;

import ar.edu.utn.isi.boardgames.infrastructure.*;
import ar.edu.utn.isi.boardgames.services.*;
import ar.edu.utn.isi.boardgames.repositories.*;
import ar.edu.utn.isi.boardgames.entities.*;

import java.io.File;
import java.net.URL;

import javax.sql.DataSource;
import jakarta.persistence.EntityManagerFactory;

public class App {
    public static void main(String[] args) {
        try {

            // 1) Inicializar BD
            DataSource ds = DataSourceProvider.get();
            DbInitializer.run(ds, "src/main/resources/sql/ddl_board_games.sql");
            System.out.println("[OK] DDL ejecutado");

            // 2) Configurar contexto para usar el método importarCsv de Acciones
            AppContext context = AppContext.getInstance();
            
            // Registrar el service en el contexto
            BoardGameService gameService = new BoardGameService();
            context.registerService(BoardGameService.class, gameService);
            
            // Configurar el path donde están los CSVs (carpeta data)
            File dataFolder = new File("src/main/resources/data");
            context.put("path", dataFolder.toURI().toURL());
            
            // 3) Usar el método importarCsv de Acciones
            Acciones acciones = new Acciones();
            acciones.importarCsv(context);
            System.out.println("[OK] CSV cargado usando Acciones.importarCsv()");

            // 4) Verificar resultados
            var gameRepo = new BoardGameRepository();
            int totalGames = gameRepo.getAllList().size();
            
            // Limpiar la pantalla y mostrar resultados de forma organizada
            System.out.println("\n" + "=".repeat(80));
            System.out.println("🎲 SISTEMA DE GESTIÓN DE JUEGOS DE MESA 🎲");
            System.out.println("=".repeat(80));
            System.out.println("✅ Total de juegos cargados: " + totalGames);

            // 5) Mostrar las 5 categorías con menor promedio de rating
            System.out.println("\n" + "🏷️  ANÁLISIS DE CATEGORÍAS");
            System.out.println("━".repeat(80));
            acciones.mostrarCategoriasConMenorRating(context);
            
            // 6) Mostrar juegos aptos para criterios específicos
            System.out.println("\n" + "🎯 BÚSQUEDA DE JUEGOS APTOS");
            System.out.println("━".repeat(80));
            
            // Ejemplo 1: Juegos para 4 jugadores, edad 12+
            acciones.mostrarJuegosAptos(context, 4, 12);
            
            // Ejemplo 2: Juegos para 2 jugadores, edad 8+
            acciones.mostrarJuegosAptos(context, 2, 8);
            
            // Ejemplo 3: Juegos para 6 jugadores, edad 14+
            acciones.mostrarJuegosAptos(context, 6, 14);
            
        } catch (Exception e) {
            System.err.println("[ERROR] Test falló: " + e.getMessage());
            e.printStackTrace();        }


    }
}
