import java.util.ArrayList;
import java.util.List;

/**
 * Data dummy 25 obat (dibuat sendiri, bukan dari internet).
 */
public class DataObat {

    public static List<Obat> dataAwal() {
        List<Obat> d = new ArrayList<>();
        d.add(new Obat("OB001", "Paracetamol 500mg", "Analgesik", 5000, 120, "2027-03-15"));
        d.add(new Obat("OB002", "Amoxicillin 500mg", "Antibiotik", 12000, 80, "2026-11-20"));
        d.add(new Obat("OB003", "Ibuprofen 400mg", "Analgesik", 7000, 60, "2027-06-10"));
        d.add(new Obat("OB004", "Cetirizine 10mg", "Antihistamin", 4500, 45, "2027-08-01"));
        d.add(new Obat("OB005", "Vitamin C 500mg", "Suplemen", 3000, 200, "2028-01-30"));
        d.add(new Obat("OB006", "Omeprazole 20mg", "Antasida", 9500, 70, "2027-02-14"));
        d.add(new Obat("OB007", "Amlodipine 5mg", "Antihipertensi", 6000, 90, "2027-01-31"));
        d.add(new Obat("OB008", "Metformin 500mg", "Antidiabetes", 5500, 150, "2027-09-05"));
        d.add(new Obat("OB009", "Salbutamol Inhaler", "Respiratori", 45000, 15, "2027-10-12"));
        d.add(new Obat("OB010", "Loratadine 10mg", "Antihistamin", 4000, 55, "2027-04-22"));
        d.add(new Obat("OB011", "Dexamethasone 0.5mg", "Kortikosteroid", 3500, 40, "2027-01-08"));
        d.add(new Obat("OB012", "Ciprofloxacin 500mg", "Antibiotik", 8500, 65, "2027-07-19"));
        d.add(new Obat("OB013", "Antasida Doen", "Antasida", 2500, 180, "2027-05-03"));
        d.add(new Obat("OB014", "Oralit Sachet", "Elektrolit", 2000, 300, "2028-02-28"));
        d.add(new Obat("OB015", "Betadine 10%", "Antiseptik", 18000, 25, "2027-11-11"));
        d.add(new Obat("OB016", "Diazepam 2mg", "Psikotropika", 4000, 20, "2027-03-30"));
        d.add(new Obat("OB017", "Ketokonazol 200mg", "Antijamur", 9000, 35, "2027-08-25"));
        d.add(new Obat("OB018", "Simvastatin 20mg", "Antikolesterol", 7500, 50, "2027-10-02"));
        d.add(new Obat("OB019", "Captopril 25mg", "Antihipertensi", 3000, 85, "2027-06-16"));
        d.add(new Obat("OB020", "Insulin Glargine", "Antidiabetes", 150000, 10, "2027-01-20"));
        d.add(new Obat("OB021", "Gentamisin Salep", "Antibiotik", 12500, 28, "2027-04-09"));
        d.add(new Obat("OB022", "Mefenamic Acid 500mg", "Analgesik", 4500, 110, "2027-02-27"));
        d.add(new Obat("OB023", "Plester Luka", "Alat Kesehatan", 8000, 60, "2028-06-01"));
        d.add(new Obat("OB024", "Masker Medis 3ply", "Alat Kesehatan", 25000, 12, "2028-12-31"));
        d.add(new Obat("OB025", "Vitamin B Complex", "Suplemen", 3500, 140, "2027-12-15"));
        return d;
    }
}
