package com.printbind.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;

@Configuration
public class FirebaseConfig {

    @Value("${firebase.config.path}")
    private String firebaseConfigPath;

    @PostConstruct
    public void init() {


        try {
//            FileInputStream serviceAccount =
//                    new FileInputStream("src/main/resources/keys/serviceAccountKey.json");
//                    new FileInputStream("src/main/resources/keys/fcm-demo-project-512e7-firebase-adminsdk-fbsvc-c563e2af86.json");

            InputStream serviceAccount;

            if (firebaseConfigPath.startsWith("classpath:")) {
                String pathInClasspath = firebaseConfigPath.replace("classpath:", "");
                serviceAccount = getClass().getClassLoader().getResourceAsStream(pathInClasspath);
                if (serviceAccount == null) {
                    throw new RuntimeException("Firebase config file not found in classpath: " + pathInClasspath);
                }
            } else {
                serviceAccount = new java.io.FileInputStream(firebaseConfigPath);
            }


            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
