package org.example;
import io.javalin.Javalin;

public class App {
    public static void main(String[] args) {
        Javalin.create()
            .get("/", ctx -> ctx.result("Hello Javalin! 🚀"))
            .start(7000);
        
        System.out.println("🎉 Server running at http://localhost:7000");
    }
}