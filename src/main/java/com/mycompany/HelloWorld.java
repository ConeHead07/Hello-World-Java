package com.mycompany;

public class HelloWorld {
  public static void main(String[] args) {
    System.out.println("Hello, World!");
    // Füge einen Logger hinzu
    java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HelloWorld.class.getName());
    logger.info("Hello, World!");
  }
}
