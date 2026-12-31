public class Rock extends Move{
    @Override
    public String getName() { return "Rock"; }

    @Override
    public int getNumber() { return 1; }

    @Override
    public String[] getArt() {
        return new String[] {
                 "-----",
               "/       \\",
               "|  Rock  |",
               "|       |",
               "\\_____/",
        };
    }
    @Override
    public boolean beats(Move other) {
        return other instanceof Scissors || other instanceof Fire;
    }
}
