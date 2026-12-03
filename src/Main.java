public class Main {
    public static void main(String[] args) {
        Turtle mormor = new Turtle();


        mormor.penColor("brown");
        mormor.forward(20);
        mormor.right(90);
        mormor.forward(40);
        mormor.right(90);
        mormor.forward(40);
        mormor.right(90);
        mormor.forward(40);
        mormor.right(90);
        mormor.forward(20);

        mormor.penColor("dark green");
        mormor.forward(110);

        for (int i = 0; i < 7; i++) {
            mormor.left(20);
            mormor.forward(6);
        }
        mormor.left(10);
        mormor.forward(60);
        mormor.right(150);
        mormor.forward(30);

        for (int i = 0; i < 7; i++) {
            mormor.left(20);
            mormor.forward(6);
        }
        mormor.left(10);
        mormor.forward(60);
        mormor.right(150);
        mormor.forward(25);

        for (int i = 0; i < 7; i++) {
            mormor.left(20);
            mormor.forward(6);
        }
        mormor.left(10);
        mormor.forward(90);

        mormor.penColor("yellow");
        mormor.left(174);
        for (int i = 0; i < 5; i++) {
            mormor.forward(20);
            mormor.left(144);
            mormor.forward(20);
            mormor.right(72);
        }
        mormor.right(114);


        mormor.penColor("dark green");
        mormor.forward(90);
        mormor.left(10);

        for (int i = 0; i < 7; i++) {
            mormor.forward(6);
            mormor.left(20);
        }
        mormor.forward(25);
        mormor.right(150);
        mormor.forward(60);
        mormor.left(10);

        for (int i = 0; i < 7; i++) {
            mormor.forward(6);
            mormor.left(20);
        }
        mormor.forward(30);
        mormor.right(150);
        mormor.forward(60);
        mormor.left(10);

        for (int i = 0; i < 7; i++) {
            mormor.forward(6);
            mormor.left(20);
        }
        mormor.forward(110);
    }
}