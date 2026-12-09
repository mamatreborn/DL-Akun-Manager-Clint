# v0.6.7-ID-clintlib: Clint Browser (AAR) dipakai DL lewat refleksi
# (ClintLibrary.init) + Intent eksplisit ke CustomTabActivity — tidak ada
# referensi kompilasi langsung. Jaga semua kelas Clint supaya R8 tidak
# membuang/mengacaknya saat build release.
-keep class com.jhaiian.clint.** { *; }
