package com.promptlabs.usuarios_perfiles;

import org.springframework.boot.SpringApplication;

public class TestUsuariosPerfilesApplication {

	public static void main(String[] args) {
		SpringApplication.from(UsuariosPerfilesApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
