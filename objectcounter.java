class objectcounter {
    static int count = 0;

    public objectcounter() {
        count++;
    }
    public static int getobjectcount() {
        return count;
    }
}
class program2 {
    public static void main(String[] args) {
        objectcounter obj = new objectcounter();
        objectcounter obj1 = new objectcounter();
        System.out.println("Number of objects created: " + objectcounter.getobjectcount());
    }
}



