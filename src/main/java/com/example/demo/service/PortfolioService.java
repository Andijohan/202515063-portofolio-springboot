package com.example.demo.service;

import com.example.demo.model.ContactMessage;
import com.example.demo.model.Profile;
import com.example.demo.model.Project;
import com.example.demo.model.Skill;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PortfolioService {

    private final Profile profile;
    private final List<Skill> skills = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();
    private final List<ContactMessage> contactMessages = new ArrayList<>();

    private final AtomicLong projectIdCounter = new AtomicLong(1);
    private final AtomicLong messageIdCounter = new AtomicLong(1);

    public PortfolioService() {
        this.profile = new Profile(
                "Andi Johan Saputra",
                "202515063",
                "Teknologi Rekayasa Perangkat Lunak (TRPL-B)",
                "/images/profil.jpeg",
                "Mahasiswa Semester 3 TRPL Politeknik Kelapa Sawit Citra Widya Edukasi yang berfokus pada pengembangan aplikasi web, purwarupa UI/UX, dan integrasi sistem untuk operasional.",
                "andijohan1705@gmail.com",
                "https://github.com/Andijohan",
                List.of(
                        "2025 - Sekarang | Politeknik Kelapa Sawit Citra Widya Edukasi — D4 Teknologi Rekayasa Perangkat Lunak",
                        "2022 - 2025 | SMK METLAND SCHOOL PARIWISATA"
                )
        );

        skills.add(new Skill(1L, "HTML"));
        skills.add(new Skill(2L, "CSS"));
        skills.add(new Skill(3L, "JavaScript"));
        skills.add(new Skill(4L, "Tailwind CSS"));
        skills.add(new Skill(5L, "MYSQL"));
        skills.add(new Skill(6L, "PHP"));
        skills.add(new Skill(7L, "Supabase"));
        skills.add(new Skill(8L, "Figma"));
        skills.add(new Skill(9L, "C#"));


        projects.add(new Project(
                projectIdCounter.getAndIncrement(),
                "Agro2Palm CWE (Sistem Peminjaman Kebun Percobaan)",
                "Aplikasi web peminjaman kebun percobaan (lokasi Setu & Subang) lengkap dengan sistem autentikasi, notifikasi responsif, halaman admin, serta cetak formulir PDF otomatis (Form A, B, dan C).",
                "HTML, Tailwind CSS, JavaScript, Supabase, jsPDF"
        ));

        projects.add(new Project(
                projectIdCounter.getAndIncrement(),
                "Web Kelas TRPL-B",
                "Website informasi kelas yang memuat daftar mahasiswa, galeri kegiatan, serta secara terstruktur dan responsif.",
                "HTML, CSS, JavaScript"
        ));
        projects.add(new Project(
                projectIdCounter.getAndIncrement(),
                "Web Portofolio Pribadi",
                "Aplikasi web portofolio dinamis yang menampilkan profil, riwayat pendidikan, keahlian, proyek, serta validasi input.",
                "HTML, CSS, Tailwind CSS, Supabase"
        ));
        projects.add(new Project(
                projectIdCounter.getAndIncrement(),
                "Web E-Commerce",
                "Perancangan desain UI/UX di Figma sekaligus pengembangan toko online dengan katalog produk, keranjang belanja, manajemen database, dan simulasi pembayaran Midtrans.",
                "Figma, PHP, MySQL, HTML, CSS, Midtrans Sandbox"
        ));
        projects.add(new Project(
                projectIdCounter.getAndIncrement(),
                "Desain UI/UX Web Desa",
                "Perancangan desain antarmuka portal informasi desa mulai dari tata letak halaman profil desa, berita kegiatan warga, layanan administrasi, hingga data kependudukan agar mudah diakses di desktop maupun mobile.",
                "Figma, UI/UX Design, Prototyping"
        ));
        projects.add(new Project(
                projectIdCounter.getAndIncrement(),
                "Aplikasi Kalkulator Sederhana",
                "Aplikasi kalkulator desktop sederhana dengan antarmuka grafis untuk operasi aritmatika dasar.",
                "C#, .NET, Windows Forms, Visual Studio 2022"
        ));
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Skill> getAllSkills() {
        return skills;
    }

    public List<Project> getAllProjects() {
        return projects;
    }

    public Optional<Project> getProjectById(Long id) {
        return projects.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public Project addProject(Project project) {
        project.setId(projectIdCounter.getAndIncrement());
        projects.add(project);
        return project;
    }

    public Optional<Project> updateProject(Long id, Project updatedProject) {
        return getProjectById(id).map(existing -> {
            existing.setJudul(updatedProject.getJudul());
            existing.setDeskripsi(updatedProject.getDeskripsi());
            existing.setTeknologi(updatedProject.getTeknologi());
            return existing;
        });
    }

    public boolean deleteProject(Long id) {
        return projects.removeIf(p -> p.getId().equals(id));
    }

    public ContactMessage saveContactMessage(ContactMessage message) {
        message.setId(messageIdCounter.getAndIncrement());
        message.setWaktuKirim(LocalDateTime.now());
        contactMessages.add(message);
        System.out.println("Pesan masuk -> Nama: " + message.getNama() + " | Email: " + message.getEmail() + " | Pesan: " + message.getPesan());
        return message;
    }

    public List<ContactMessage> getAllContactMessages() {
        return contactMessages;
    }
}
