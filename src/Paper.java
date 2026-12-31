public class Paper extends Move{
    @Override
    public String getName() { return "Paper";}

    @Override
    public int getNumber() { return 2;}

    @Override
    public String[] getArt() {
        return new String[] {
                "_______",
                "       " ,
                " paper ",
                "       ",
                "_______"
        };
    }
}

@Override
public boolean beats(Move other) { return other instanceof Rock || other instanceof Water; }
}