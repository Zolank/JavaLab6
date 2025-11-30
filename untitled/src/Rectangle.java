// Прямоугольник
class Rectangle extends Parallelogram {
    public Rectangle(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    @Override
    public double area() {
        double width = Math.hypot(getP2().x - getP1().x, getP2().y - getP1().y);
        double height = Math.hypot(getP3().x - getP2().x, getP3().y - getP2().y);
        return width * height;
    }
}