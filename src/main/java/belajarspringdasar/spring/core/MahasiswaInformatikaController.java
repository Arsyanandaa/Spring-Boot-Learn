package belajarspringdasar.spring.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MahasiswaInformatikaController {

    private final DataMahasiswa datamahasiswa;

    @Autowired
    public MahasiswaInformatikaController(DataMahasiswa datamahasiswa) {
        this.datamahasiswa = datamahasiswa;
    }
    public void dataUMM(String nama, String nim) {
        datamahasiswa.dataUMM(nama, nim);
    }
}