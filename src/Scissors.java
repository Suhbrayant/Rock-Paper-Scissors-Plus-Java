public class Scissors extends Move{

    @Override
    public String getName() { return "Scissors", }

    @Override
    public int getNumber() { return 3; }

    @Override
    public String[] getArt() {
        return new String[] {
                " \\   /  ",
                "  \\ /   ",
                "   /\\   ",
                "  /  \\  ",
                " (-)  (-)",
        };
    }
@Override
    public boolean beats(Move other ) { return other instanceof Paper || other instanceof Water}
}
