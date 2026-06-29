package belajarspringdasar.spring.core.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sample {
    private String idSampel;
    private String namaSampel;
    private String namaPerusahaan;
    private LocalDateTime waktuDiterima = LocalDateTime.now();
    private String idPetugasPenerima;
    private String kondisiFisik;
    private String tingkatUrgensi;
    private String statusKanban;
    private String fotoSampelUrl;
}