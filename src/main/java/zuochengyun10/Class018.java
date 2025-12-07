package zuochengyun10;
//(B卷,100分)- 告警抑制（Java & JS & Python & C）
public class Class018 {


    public static void main(String[] args) {
        String[] alarmRelation = {"F G","C B","A G","A0 A"};
        String alarms="A B C D E";
        int i=0;
        for (String s : alarmRelation) {
            String[] split = s.split(" ");
            String alarm=split[0];
            String alarmS=split[1];
            if (alarms.contains(alarm)&&alarms.contains(alarmS)) {
                alarmRelation[i]=alarmS;
            }else {
                alarmRelation[i]="";
            }
            i++;
        }
        for (String s : alarmRelation) {
            if (!s.equals("")) {
                alarms=alarms.replace(s, "").replace(" ", "");
            }
        }
        System.out.println(alarms);

    }
}
