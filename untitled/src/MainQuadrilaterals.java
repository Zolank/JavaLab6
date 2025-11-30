// Пример использования
public class MainQuadrilaterals {
    public static void main(String[] args) {
        Trapezoid t = new Trapezoid(new Point(0,0), new Point(4,0), new Point(3,3), new Point(1,3));
        Parallelogram p = new Parallelogram(new Point(0,0), new Point(4,0), new Point(5,3), new Point(1,3));
        Rectangle r = new Rectangle(new Point(0,0), new Point(4,0), new Point(4,3), new Point(0,3));
        Square s = new Square(new Point(0,0), new Point(2,0), new Point(2,2), new Point(0,2));

        System.out.println("Trapezoid area: " + t.area());
        System.out.println("Parallelogram area: " + p.area());
        System.out.println("Rectangle area: " + r.area());
        System.out.println("Square area: " + s.area());
    }
}