package com.example.demo.model;

import java.util.List;

public class Profile {
    private String nama;
    private String nim;
    private String programStudi;
    private String fotoUrl;
    private String deskripsi;
    private String email;
    private String githubUrl;
    private List<String> pendidikan;

    public Profile() {
    }

    public Profile(String nama, String nim, String programStudi, String fotoUrl,
                   String deskripsi, String email, String githubUrl, List<String> pendidikan) {
        this.nama = nama;
        this.nim = nim;
        this.programStudi = programStudi;
        this.fotoUrl = fotoUrl;
        this.deskripsi = deskripsi;
        this.email = email;
        this.githubUrl = githubUrl;
        this.pendidikan = pendidikan;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getProgramStudi() { return programStudi; }
    public void setProgramStudi(String programStudi) { this.programStudi = programStudi; }

    public String getFotoUrl() { return fotoUrl; }
    public void setFotoUrl(String fotoUrl) { this.fotoUrl = fotoUrl; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }

    public List<String> getPendidikan() { return pendidikan; }
    public void setPendidikan(List<String> pendidikan) { this.pendidikan = pendidikan; }
}
