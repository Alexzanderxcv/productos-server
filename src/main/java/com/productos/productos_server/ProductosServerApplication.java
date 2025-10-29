package com.productos.productos_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ProductosServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductosServerApplication.class, args);
	}

}
