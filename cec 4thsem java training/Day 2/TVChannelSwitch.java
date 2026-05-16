public class TVChannelSwitch {

    public static void main(String[] args) {

        int channel = 3;   

        switch (channel) {
            case 1:
                System.out.println("Channel 1: Sports Live");
                break;
            case 2:
                System.out.println("Channel 2: Movie Marathon");
                break;
            case 3:
                System.out.println("Channel 3: News 24x7");
                break;
            case 4:
                System.out.println("Channel 4: Cartoon Network");
                break;
            case 5:
                System.out.println("Channel 5: Music Hits");
                break;
            default:
                System.out.println("Invalid channel! Please select 1–5.");
        }
    }
}
