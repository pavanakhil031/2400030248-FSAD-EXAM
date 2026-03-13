package com.klef.fsad.exam;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Client_Demo {

	public static void main(String[] args) {
		
		SessionFactory factory = new Configuration().configure().buildSessionFactory();
		Session session = factory.openSession();
		
		Transaction tx = session.beginTransaction();
		
		HospitalEntity h = new HospitalEntity();
		
		h.setName("Apollo Hospital");
		h.setDescription("Multi Speciality Hospital");
		h.setDate(2024);
		h.setStatus("Active");
		
		session.save(h);
		
		tx.commit();
		
		System.out.println("Record Inserted with ID : " + h.getId());
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter ID to view record: ");
		int id = sc.nextInt();
		
		HospitalEntity h2 = session.get(HospitalEntity.class, id);
		
		if(h2 != null)
		{
			System.out.println("Hospital ID : " + h2.getId());
			System.out.println("Name : " + h2.getName());
			System.out.println("Description : " + h2.getDescription());
			System.out.println("Date : " + h2.getDate());
			System.out.println("Status : " + h2.getStatus());
		}
		else
		{
			System.out.println("Record Not Found");
		}
		
		session.close();
		factory.close();
	}
}