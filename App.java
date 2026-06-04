package com.codegnan;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.entity.Passenger;
import com.entity.Ticket;
import com.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== Railway Reservation System =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:

                sc.nextLine();

                System.out.print("Passenger Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();

                sc.nextLine();

                System.out.print("Gender: ");
                String gender = sc.nextLine();

                System.out.print("Train Name: ");
                String train = sc.nextLine();

                System.out.print("Source: ");
                String source = sc.nextLine();

                System.out.print("Destination: ");
                String destination = sc.nextLine();

                Passenger p =
                    new Passenger(name, age, gender);

                Ticket t =
                    new Ticket(train, source,
                            destination, p);

                Session session =
                    HibernateUtil.getSessionFactory()
                    .openSession();

                Transaction tx =
                    session.beginTransaction();

                session.save(t);

                tx.commit();

                session.close();

                System.out.println("Ticket Booked Successfully");

                break;

            case 2:

                Session session2 =
                    HibernateUtil.getSessionFactory()
                    .openSession();

                List<Ticket> tickets =
                    session2.createQuery("from Ticket",
                            Ticket.class).list();

                for(Ticket ticket : tickets) {

                    System.out.println(
                        ticket.getTicketId() + " "
                        + ticket.getPassenger().getName()
                        + " "
                        + ticket.getTrainName()
                        + " "
                        + ticket.getSource()
                        + " -> "
                        + ticket.getDestination());
                }

                session2.close();

                break;

            case 3:

                System.out.print("Enter Ticket ID: ");
                int id = sc.nextInt();

                Session session3 =
                    HibernateUtil.getSessionFactory()
                    .openSession();

                Transaction tx3 =
                    session3.beginTransaction();

                Ticket ticket =
                    session3.get(Ticket.class, id);

                if(ticket != null) {
                    session3.delete(ticket);
                    System.out.println("Ticket Cancelled");
                }
                else {
                    System.out.println("Ticket Not Found");
                }

                tx3.commit();
                session3.close();

                break;

            case 4:
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}