package com.rentcar.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/** Encapsulation utilitas validasi: semua pesan input dibuat ramah dalam bahasa Indonesia. */
public final class Validator {
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT);
    private Validator() { }
    public static String wajib(String value, String label) { if (value == null || value.isBlank()) throw new IllegalArgumentException(label + " wajib diisi."); return value.trim(); }
    public static BigDecimal harga(String value) { String text = wajib(value, "Harga"); try { BigDecimal number = new BigDecimal(text); if (number.signum() <= 0) throw new IllegalArgumentException("Harga harus lebih dari 0."); return number; } catch (NumberFormatException e) { throw new IllegalArgumentException("Harga harus berupa angka yang valid."); } }
    public static String hp(String value) { String text = wajib(value, "Nomor HP"); if (!text.matches("\\d{10,15}")) throw new IllegalArgumentException("Nomor HP hanya boleh angka dengan panjang 10 sampai 15 digit."); return text; }
    public static LocalDate tanggal(String value, String label) { String text = wajib(value, label); try { return LocalDate.parse(text, DATE); } catch (DateTimeParseException e) { throw new IllegalArgumentException(label + " harus berformat YYYY-MM-DD."); } }
    public static void rentangTanggal(LocalDate mulai, LocalDate kembali) { if (!kembali.isAfter(mulai)) throw new IllegalArgumentException("Tanggal kembali harus setelah tanggal sewa."); }
}
