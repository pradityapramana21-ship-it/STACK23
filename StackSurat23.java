public class StackSurat23 {
    Surat23[] stack;
    int size;
    int top;
    public StackSurat23(int size) {
        this.size = size;
        stack = new Surat23[size];
        top = -1; }
    public boolean isFull() {
        return top == size - 1; }
    public boolean isEmpty() {
        return top == -1; }
    public void push(Surat23 surat) {
        if (!isFull()) {
            top++;
            stack[top] = surat;
        } else {
            System.out.println("Stack penuh! Tidak bisa menerima surat lagi."); } }
    public Surat23 pop() {
        if (!isEmpty()) {
            Surat23 s = stack[top];
            top--;
            return s;
        } else {
            System.out.println("Stack kosong! Tidak ada surat untuk diproses.");
            return null; } }
    public Surat23 peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("Stack kosong! Tidak ada surat.");
            return null; } }
    public void cariSurat(String nama) {
        boolean ketemu = false;
        for (int i = 0; i <= top; i++) {
            if (stack[i].namaMahasiswa.equalsIgnoreCase(nama)) {
                ketemu = true;
                System.out.println("Surat ditemukan: " + stack[i].idSurat + " - " + stack[i].namaMahasiswa);} }
        if (!ketemu) {
            System.out.println("Surat izin atas nama " + nama + " tidak ditemukan."); } }
}

