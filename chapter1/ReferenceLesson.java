package chapter1;

public class ReferenceLesson {
    public static void main(String[] args) {
        java.util.Date today = new java.util.Date();
        String greeting = "How are you?"; 
        System.out.println(args[1]);
        // paano po kapag single quote ?
        char monsterClass = 'S';
        // ❌ char monsterClass = "S";
        // ❌ String name = 'a';
        // ❌ String name = 'a' + 'b';
        // ✔️ String name = 'a' + "b";
        // java chapter1/ReferenceLesson "test" 'Test 2 the world'
        
    }
}