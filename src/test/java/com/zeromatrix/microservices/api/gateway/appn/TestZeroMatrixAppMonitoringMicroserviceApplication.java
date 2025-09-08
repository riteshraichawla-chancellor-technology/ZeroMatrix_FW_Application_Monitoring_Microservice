package com.zeromatrix.microservices.api.gateway.appn;

import org.springframework.boot.SpringApplication;

public class TestZeroMatrixAppMonitoringMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.from(ZeroMatrixAppMonitoringMicroserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
