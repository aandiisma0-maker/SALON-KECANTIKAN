package salon.model;

public class Booking {
    private int id;
    private int userId;
    private String namaUser;   // hasil join
    private int layananId;
    private String namaLayanan; // hasil join
    private String tanggal;
    private String jam;
    private String terapis;
    private String status;
    private double total;
    private String dibuatPada;

    public Booking() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getNamaUser() { return namaUser; }
    public void setNamaUser(String namaUser) { this.namaUser = namaUser; }

    public int getLayananId() { return layananId; }
    public void setLayananId(int layananId) { this.layananId = layananId; }

    public String getNamaLayanan() { return namaLayanan; }
    public void setNamaLayanan(String namaLayanan) { this.namaLayanan = namaLayanan; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }

    public String getJam() { return jam; }
    public void setJam(String jam) { this.jam = jam; }

    public String getTerapis() { return terapis; }
    public void setTerapis(String terapis) { this.terapis = terapis; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getDibuatPada() { return dibuatPada; }
    public void setDibuatPada(String dibuatPada) { this.dibuatPada = dibuatPada; }
}
