public abstract class Move {
    public abstract String getName();

    public abstract int getNumber();

    public abstract String[] getArt();

    public abstract boolean beats(Move other);
}
