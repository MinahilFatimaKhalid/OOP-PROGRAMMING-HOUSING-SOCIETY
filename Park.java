class Park {
    String name;
    String id;
    Shape shape;
    double depth1, depth2, width1, width2, front, back;

    Park(int r, Shape shape, double depth1, double width1, String name) {
        this.id = String.valueOf(r);
        this.shape = shape;
        this.depth1 = depth1;
        this.width1 = width1;
        this.name = name;
    }

    Park(int r, Shape shape, double depth1, double width1, double depth2, double width2, String name) {
        this(r, shape, depth1, width1, name);
        this.depth2 = depth2;
        this.width2 = width2;
    }

    Park(int r, Shape shape, double depth1, double front, double back, String name) {
        this.id = String.valueOf(r);
        this.shape = shape;
        this.depth1 = depth1;
        this.front = front;
        this.back = back;
        this.name = name;
    }

    double calculateArea() {
        if (shape == Shape.RECTANGLE) return width1 * depth1;
        if (shape == Shape.TRAPEZOID) return ((front + back) / 2.0) * depth1;
        if (shape == Shape.L_SHAPE) return (width1 * depth1) + (width2 * depth2);
        return 0;
    }

    @Override
    public String toString() { return String.format("%s %s %s %.2f", name, id, shape, calculateArea()); }
    String chart() { return "P"; }
}


