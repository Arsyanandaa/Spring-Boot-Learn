package belajarspringdasar.spring.core;
import org.springframework.stereotype.Component;

@Component
public class SiswaInformatika implements DataMahasiswa{
    
    @Override
    public void dataUMM(String nama, String nim) {
        System.out.println("Nama Mahasiswa : " + nama + ", NIM : " + nim);
    }
}
