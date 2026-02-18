package com.sregion.publisher;

import com.sregion.service.soap.S_RegionServiceSoap;

import jakarta.xml.ws.Endpoint;

public class S_RegionPublisher {
	
	public static void main(String[] args) {
		Endpoint.publish("http://localhost:7575/ws/region",
				new S_RegionServiceSoap());
		
		System.out.println("WEB SERVICE SOAP - WSDL (WEB SERVICE DESCRIPTION LANGUAJE)");
		System.out.println("PUBLICADO EN XML");
		System.out.println("http://localhost:7575/ws/region?wsdl");
		
	}

}