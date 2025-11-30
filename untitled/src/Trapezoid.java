// Трапеция
class Trapezoid extends Quadrilateral {
    public Trapezoid(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    public double area() {
        // Используем формулу трапеции (приближенно, как среднее оснований * высота)
        double base1 = Math.hypot(getP2().x - getP1().x, getP2().y - getP1().y);
        double base2 = Math.hypot(getP4().x - getP3().x, getP4().y - getP3().y);
        double height = Math.abs(getP1().y - getP3().y);
        return (base1 + base2) / 2 * height;
    }
}