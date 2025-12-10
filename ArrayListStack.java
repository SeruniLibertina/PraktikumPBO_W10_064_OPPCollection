import java.util.ArrayList;

// Membuat kelas generik Stack dengan tipe T
public class ArrayListStack<T> {
    
    // Menggunakan ArrayList sebagai backing store (tidak perlu maxsize)
    private ArrayList<T> items; 

    // Constructor
    public ArrayListStack() {
        items = new ArrayList<>();
    }

    // Push: Menambahkan item ke Stack (menggunakan add di akhir List)
    public void push(T item) {
        items.add(item); 
    }

    // Pop: Menghapus dan mengembalikan item dari atas Stack (akhir List)
    public T pop() {
        if (isEmpty()) {
            throw new ArrayStackException("Underflow Error");
        }
        // Mengambil dan menghapus elemen terakhir (posisi size-1)
        return items.remove(items.size() - 1); 
    }

    // IsEmpty: Mengecek apakah Stack kosong
    public boolean isEmpty() {
        return items.isEmpty(); // Menggunakan metode isEmpty() dari ArrayList
    }

    // Pengecualian internal (sesuai kode asli)
    public static class ArrayStackException extends RuntimeException {
        public ArrayStackException(String message) {
            super(message);
        }
    }

    // Main method untuk testing
    public static void main(String[] args) {
        // Menggunakan tipe data Integer untuk testing
        ArrayListStack<Integer> stack = new ArrayListStack<>();
        
        // Push items
        stack.push(1);
        stack.push(2);
        stack.push(3);
        
        // Pop and print
        System.out.println("Popping: " + stack.pop()); // Output: 3
        System.out.println("Popping: " + stack.pop()); // Output: 2
        System.out.println("Popping: " + stack.pop()); // Output: 1
        
        // Testing Underflow Error
        // System.out.println(stack.pop()); 
    }
}