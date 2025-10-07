package br.com.acbueno.vargina.consumer.util;

import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class InstanceInfo  {
	
	private int port;
	private final String instanceId;
	private final String hostname;
	private final String pid;
	
	public InstanceInfo() {
		this.pid = ManagementFactory.getRuntimeMXBean().getName().split("@")[0];
		
		String host;
		
		try {
			host = InetAddress.getLocalHost().getHostName();
		} catch (UnknownHostException e) {
			host = "unknown-host";
		}
		
		this.hostname = host;
		this.instanceId = UUID.randomUUID().toString().substring(0, 6);
		System.out.println(" Instancia iniciada: " + getInstanceIndentifier());
		
	}
	
	public String getInstanceIndentifier() {
		return hostname + "-" + pid + "-" + instanceId;
	}
	
	
	
	

}
