/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.arquitecsoft.ws.businesssuiteapp.integrations;

import jakarta.activation.DataHandler;
import jakarta.activation.FileDataSource;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.Authenticator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Properties;

public class SendComplaintEmail {

    public static void main(String[] args) {
        try {
            String archivos_adjuntos = "D:/futbol.jpg";
            String archivos_adjuntos_nombre = "futbol.jpg";
            String patron = ";";
            String[] dividido_adj, dividido_adj_nom;
            dividido_adj = archivos_adjuntos.split(patron);
            dividido_adj_nom = archivos_adjuntos_nombre.split(patron);
            // se obtiene el objeto Session. La configuración es para 
            // una cuenta de gmail. 
            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.setProperty("mail.smtp.starttls.enable", "true");
            props.setProperty("mail.smtp.port", "587");
            props.setProperty("mail.smtp.user", "jesdud15@gmail.com");
            props.setProperty("mail.smtp.auth", "true");

            Session session = Session.getDefaultInstance(props, null);
            // session.setDebug(true); 

            // Se compone la parte del texto 
            BodyPart texto = new MimeBodyPart();
            texto.setText("Texto del mensaje");
            List<BodyPart> bp = new LinkedList<BodyPart>();//<-------creamos una lista de adjuntos 
            // Se compone el adjunto con la imagen 

            for (int i = 0; i <= dividido_adj.length - 1; i++) {
                BodyPart adjunto = new MimeBodyPart();
                adjunto.setDataHandler(new DataHandler(new FileDataSource(dividido_adj[i])));
                adjunto.setFileName(dividido_adj_nom[i]);
                bp.add(adjunto);//<----------------añadimos el elemento a la lista 
            }

            // Una MultiParte para agrupar texto e imagen. 
            MimeMultipart multiParte = new MimeMultipart();
            multiParte.addBodyPart(texto);

            Iterator it = bp.iterator();//<------------la iteramos 
            while (it.hasNext())//<----------------la recorremos 
            {
                BodyPart attach = (BodyPart) it.next();//<------------obtenemos el objeto 
                multiParte.addBodyPart(attach);//<-----------------finalmente lo añadimos al mensaje 
            }

            // Se compone el correo, dando to, from, subject y el 
            // contenido. 
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress("jesdud15@gmail.com"));
            message.addRecipient(
                    Message.RecipientType.TO,
                    new InternetAddress("jesusdp@arquitecsoft.com"));
            message.setSubject("Hola");
            message.setContent(multiParte);

            // Se envia el correo. 
            Transport t = session.getTransport("smtp");
            t.connect("jesusdp@arquitecsoft.com", "cn4mpio4102");
            t.sendMessage(message, message.getAllRecipients());
            t.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int enviarCorreo(
            String host,
            String correoFrom,
            String correoTo,
            String clave,
            String puerto,
            String fullPathAttach, String attachName, String cuerpo, String asunto) {
        int nuOk = -1;
        final String username = correoFrom;
        final String password = clave;
        System.out.println("Send Email...");
        //System.out.println("Send Email host" + host);
        //System.out.println("Send Email correoFrom" + correoFrom);
        //System.out.println("Send Email correoTo" + correoTo);
        //System.out.println("Send Email clave" + clave);
        //System.out.println("Send Email puerto" + puerto);
        try {
            String archivos_adjuntos = fullPathAttach;
            String archivos_adjuntos_nombre = attachName;
            String patron = ";";
            String[] dividido_adj, dividido_adj_nom;
            dividido_adj = archivos_adjuntos.split(patron);
            dividido_adj_nom = archivos_adjuntos_nombre.split(patron);

            //String host = datosProp[0];
            //String correo = getParametrosImp("CEO_APPMOVIL_CORREO");
            //String clave = getParametrosImp("CEO_APPMOVIL_PASSWD");
            //String puerto = datosProp[3];
            // se obtiene el objeto Session. La configuración es para 
            // una cuenta de gmail. 
            Properties props = new Properties();
            props.put("mail.smtp.host", host);
            props.setProperty("mail.smtp.starttls.enable", "true");
            props.setProperty("mail.smtp.port", puerto);
            //props.setProperty("mail.smtp.user", correoFrom);
            //props.setProperty("mail.smtp.password", clave);
            props.setProperty("mail.smtp.auth", "true");

            //Session session = Session.getDefaultInstance(props, null);
            Session session = Session.getInstance(props,
                    new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(username, password);
                }
            });
            // session.setDebug(true); 

            // Se compone la parte del texto 
            BodyPart texto = new MimeBodyPart();
            texto.setText(cuerpo);
            List<BodyPart> bp = new LinkedList<BodyPart>();//<-------creamos una lista de adjuntos 
            // Se compone el adjunto con la imagen 

            for (int i = 0; i <= dividido_adj.length - 1; i++) {
                BodyPart adjunto = new MimeBodyPart();
                adjunto.setDataHandler(new DataHandler(new FileDataSource(dividido_adj[i])));
                adjunto.setFileName(dividido_adj_nom[i]);
                bp.add(adjunto);//<----------------añadimos el elemento a la lista 
            }

            // Una MultiParte para agrupar texto e imagen. 
            MimeMultipart multiParte = new MimeMultipart();
            multiParte.addBodyPart(texto);

            Iterator it = bp.iterator();//<------------la iteramos 
            while (it.hasNext())//<----------------la recorremos 
            {
                BodyPart attach = (BodyPart) it.next();//<------------obtenemos el objeto 
                multiParte.addBodyPart(attach);//<-----------------finalmente lo añadimos al mensaje 
            }

            // Se compone el correo, dando to, from, subject y el 
            // contenido. 
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(correoFrom));
            message.addRecipient(
                    Message.RecipientType.TO,
                    new InternetAddress(correoTo));
            message.setSubject(asunto);
            message.setContent(multiParte);

            // Se envia el correo. 
            //Transport t = session.getTransport("smtp");
            //t.connect(correoFrom, clave);
            //t.sendMessage(message, message.getAllRecipients());
            //t.close();
            Transport.send(message);

            System.out.println("Successfully Send Email...");
            nuOk = 0;
        } catch (Exception e) {
            nuOk = -1;
            e.printStackTrace();
        }

        return nuOk;
    }
}
