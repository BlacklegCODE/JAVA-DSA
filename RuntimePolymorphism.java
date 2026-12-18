class Main
    {
        public static void main(String[] args)
        {
            Shape s = new Circle();
            s.area();
            s = new Rect();
            s.area();
        }
    }
class Shape
    {
        public void area()
        {
            System.out.println("Calculating area :");
        }
    }
class Circle extends Shape
    {
        public void area()
        {
            System.out.println("Calculating circle area ");
        }
    }
class Rect extends Shape
    {
        public void area()
        {
            System.out.println("Calculating Square area");
        }



    }



