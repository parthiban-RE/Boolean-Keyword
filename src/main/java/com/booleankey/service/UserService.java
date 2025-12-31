package com.booleankey.service;


import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.expression.ParseException;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.booleankey.model.Dataowner;
import com.booleankey.model.User;
import com.booleankey.repository.DataownerRepository;
import com.booleankey.repository.UserRepository;






@Service
public class UserService {
	
	private static final String DBConnection = null;	
    String emailid ="";
	
    @Autowired
	private UserRepository userRepo;
    
    @Autowired
	private DataownerRepository dataRepo;
    
   
    
	   //USER REGISTRATION//

		public ResponseEntity<String> userregistration(User data) {
			boolean isAlreadyExisted = userRepo.existsByemail(data.getEmail());
			if (isAlreadyExisted) {
				return ResponseEntity.ok("Email Id Is Already Exited");
			}

			userRepo.save(data);
			return ResponseEntity.ok("Successfully registered");
		}

		
		 //USER REGISTRATION//

		public ResponseEntity<String> dataownerregistration(Dataowner data) {
			boolean isAlreadyExisted = dataRepo.existsByemail(data.getEmail());
			if (isAlreadyExisted) {
				return ResponseEntity.ok("Email Id Is Already Exited");
			}

			dataRepo.save(data);
			return ResponseEntity.ok("Successfully registered");
		}
		
		   
			
			

            // ****** EMAIL ******* //

			/*
			 * @Autowired private JavaMailSender mailSender;
			 * 
			 * @Value("${spring.mail.username}") private String email;
			 * 
			 * public void sendSimpleEmail(String toEmail, String body, String subject) {
			 * SimpleMailMessage message = new SimpleMailMessage(); message.setFrom(email);
			 * message.setTo(toEmail); message.setText(body); message.setSubject(subject);
			 * mailSender.send(message); System.out.println("Mail Send...");
			 * 
			 * }
			 */
			
				
			 //*****KEY GENERATE*****//	
			
			
			public  String[] generateKeys() {
		        String privateKeyBase64 = null;
		        String publicKeyBase64 = null;

		        try {
		            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
		            keyPairGenerator.initialize(2048); // Adjust key size as needed
		            KeyPair keyPair = keyPairGenerator.generateKeyPair();
		            PublicKey publicKey = keyPair.getPublic();
		            PrivateKey privateKey = keyPair.getPrivate();
		            Base64.Encoder encoder = Base64.getEncoder();

		            privateKeyBase64 = encoder.encodeToString(privateKey.getEncoded());
		            publicKeyBase64 = encoder.encodeToString(publicKey.getEncoded());

		        } catch (NoSuchAlgorithmException e) {
		            e.printStackTrace();
		        }

		        System.out.println("Private Key (Base64): " + privateKeyBase64);
		        System.out.println("Public Key (Base64): " + publicKeyBase64);

		        String[] keys = new String[2];
		        keys[0] = privateKeyBase64;
		        keys[1] = publicKeyBase64;

		        return keys;
		    }
	

			
}
