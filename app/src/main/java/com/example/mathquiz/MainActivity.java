package com.example.mathquiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Déclaration des vues (UI Components)
    private TextView tvNombre1;
    private TextView tvNombre2;
    private TextView tvOperateur;
    private TextView tvResultat;
    private Button btnAddition;
    private Button btnSoustraction;
    private Button btnMultiplication;
    private Button btnGenerer;

    // Variables pour stocker les nombres générés
    private int nombre1;
    private int nombre2;

    // Constantes pour les limites des nombres aléatoires
    private static final int MIN_NOMBRE = 111;
    private static final int MAX_NOMBRE = 999;

    // Générateur de nombres aléatoires
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation du générateur aléatoire
        random = new Random();

        // Récupération des références des vues
        initialiserVues();

        // Configuration des écouteurs d'événements
        configurerEcouteurs();

        // Génération initiale des nombres
        genererNouveauxNombres();
    }

    private void initialiserVues() {
        tvNombre1 = findViewById(R.id.tvNombre1);
        tvNombre2 = findViewById(R.id.tvNombre2);
        tvOperateur = findViewById(R.id.tvOperateur);
        tvResultat = findViewById(R.id.tvResultat);
        btnAddition = findViewById(R.id.btnAddition);
        btnSoustraction = findViewById(R.id.btnSoustraction);
        btnMultiplication = findViewById(R.id.btnMultiplication);
        btnGenerer = findViewById(R.id.btnGenerer);
    }

    private void configurerEcouteurs() {
        // Écouteur pour le bouton Addition
        btnAddition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                effectuerOperation(TypeOperation.ADDITION);
            }
        });

        // Écouteur pour le bouton Soustraction
        btnSoustraction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                effectuerOperation(TypeOperation.SOUSTRACTION);
            }
        });

        // Écouteur pour le bouton Multiplication
        btnMultiplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                effectuerOperation(TypeOperation.MULTIPLICATION);
            }
        });

        // Écouteur pour le bouton Générer
        btnGenerer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                genererNouveauxNombres();
                reinitialiserAffichage();
            }
        });
    }


    private void genererNouveauxNombres() {
        // Génération de deux nombres aléatoires
        nombre1 = random.nextInt(MAX_NOMBRE - MIN_NOMBRE + 1) + MIN_NOMBRE;
        nombre2 = random.nextInt(MAX_NOMBRE - MIN_NOMBRE + 1) + MIN_NOMBRE;

        // Affichage des nombres dans les TextView
        tvNombre1.setText(String.valueOf(nombre1));
        tvNombre2.setText(String.valueOf(nombre2));
    }

    /**
     * Effectue l'opération mathématique sélectionnée
     * @param type Le type d'opération à effectuer
     */
    private void effectuerOperation(TypeOperation type) {
        int resultat = 0;
        String symbole = "";

        // Calcul selon le type d'opération
        switch (type) {
            case ADDITION:
                resultat = nombre1 + nombre2;
                symbole = "+";
                break;

            case SOUSTRACTION:
                resultat = nombre1 - nombre2;
                symbole = "-";
                break;

            case MULTIPLICATION:
                resultat = nombre1 * nombre2;
                symbole = "×";
                break;
        }

        // Affichage du symbole de l'opération et du résultat
        tvOperateur.setText(symbole);
        tvResultat.setText(String.valueOf(resultat));
    }

    /**
     * Réinitialise l'affichage du résultat et de l'opérateur
     */
    private void reinitialiserAffichage() {
        tvOperateur.setText("?");
        tvResultat.setText("?");
    }

    /**
     * Énumération pour les types d'opérations mathématiques
     */
    private enum TypeOperation {
        ADDITION,
        SOUSTRACTION,
        MULTIPLICATION
    }
}