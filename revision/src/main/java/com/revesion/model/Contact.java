package com.revesion.model;

public class Contact {
    public String nom;
    public String email;
    public String telefone;




    public Contact (String nom, String email, String telefone){
      this.nom=nom;
      this.email=email;
      this.telefone=telefone;
    }

    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        return;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        return;
    }
    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        return;
    }

}

