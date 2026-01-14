public enum CardinalPoint {
    NORTH("Nord"),
    EAST("Est"),
    SOUTH("Sud"),
    WEST("Ouest");

    private String name;

    CardinalPoint(final String name) {
        this.name = name;
    }

    CardinalPoint turnRight() {
        return CardinalPoint.values()[(this.ordinal() + 1) % CardinalPoint.values().length];
    }

    CardinalPoint turnLeft() {
        return CardinalPoint.values()[((this.ordinal() - 1) + CardinalPoint.values().length) % CardinalPoint.values().length];
    }
}
