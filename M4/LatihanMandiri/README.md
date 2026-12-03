# Dokumentasi Latihan Mandiri Minggu 4

## Mengulangi Kesalahan
![Mengulangi Kesalahan](./image/MengulangiKesalahan.png)

## Hasil Perbaikan Kesalahan
![Hasil Perbaikan Kesalahan](./image/HasilPerbaikanKesalahan.png)

## Diagram Panah: State Turun, Event Naik
```mermaid
flowchart TD
    FL["FormLaporan (State Owner)<br/>judul, lokasi, deskripsi, galatJudul"]

    KT1["KolomTeks (Judul)"]
    KT2["KolomTeks (Lokasi)"]
    KT3["KolomTeks (Deskripsi)"]
    PR["Text (Pratinjau)"]
    BTN["Button (Kosongkan)"]

    FL -- "State turun: value, label, pesanGalat" --> KT1
    KT1 -- "Event naik: onValueChange" --> FL

    FL -- "State turun: value, label" --> KT2
    KT2 -- "Event naik: onValueChange" --> FL

    FL -- "State turun: value, label" --> KT3
    KT3 -- "Event naik: onValueChange" --> FL

    FL -- "State turun: judul, lokasi, deskripsi" --> PR
    BTN -- "Event naik: onClick" --> FL
```
