package zuochengyun10;

import lombok.Data;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//(B卷,100分)- 热点网站统计（Java & JS & Python）
public class Class039 {

    static Pattern reg = Pattern.compile("^\\d+$");

    // cache记录每个url出现次数
    static HashMap<String, Integer> cache = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String tmp = sc.nextLine();

            if (reg.matcher(tmp).find()) {
                // 如果输入的是正整数
                System.out.println(sortURL(Integer.parseInt(tmp)));
            } else {
                // 输入的是url
                cache.put(tmp, cache.getOrDefault(tmp, 0) + 1);
            }
        }
    }

    public static String sortURL(int n) {
        StringJoiner sj = new StringJoiner(",");

        cache.entrySet().stream()
                .sorted(
                        (a, b) ->
                                Objects.equals(a.getValue(), b.getValue())
                                        ? a.getKey().compareTo(b.getKey())
                                        : b.getValue() - a.getValue())
                .limit(n)
                .map(ele -> ele.getKey())
                .forEach(url -> sj.add(url));



        return sj.toString();
    }

//    public static void calc(String input) {
////        先计数有多少个top数字
//        Pattern pattern = Pattern.compile("\\n(\\d+)\\n");
//        Matcher matcher = pattern.matcher(input+"\n");
//        StringBuffer point = new StringBuffer();
//        while (matcher.find()) {
//            point.append(matcher.group(1)).append(",");
//        }
//        point.deleteCharAt(point.length() - 1);
//
//        String[] cntStr = point.toString().split(","); //这是 topN的地方
//
//        String[] websites = input.split("\n");  //这个是总共有多少条数据
//
//        HashMap<String, Integer> map = new HashMap<>(); // 存储不同网站在的位置  网站，索引
//
//        ArrayList<Group> groups = new ArrayList<>();
//
//        StringBuffer str = new StringBuffer();
//
//        int count = 0;
//        for (String website : websites) {
//            if (website.equals(cntStr[count])){
//                int topNum=Integer.parseInt(cntStr[count]);
//                count++;
//                Object[] groups1=new Object[topNum];
//                System.arraycopy(groups.toArray(),0,groups1,0,topNum);
//
//                Arrays.sort(array,Group::compareTo);
//                for (int i = 0; i < topNum; i++) {
//                    str.append(array[i].getWebsite()).append(",");
//                }
//                System.out.println(str.toString().replaceAll(",$", ""));
//                str.setLength(0);
//            }else {
//                if (map.containsKey(website)) {
//                    Integer i = map.get(website);
//                    Group group = groups.get(i);
//                    group.setWebsiteCnt(group.getWebsiteCnt()+1);
//                    groups.set(i,group);
//                }else{
//                    groups.add(new Group(website,1));
//                    map.put(website,groups.size()-1);
//                }
//            }
//        }

//    }
//    public static void main(String[] args) {
//        String string="news.qq.com\n" +
//                "news.sina.com.cn\n" +
//                "news.qq.com\n" +
//                "news.qq.com\n" +
//                "game.163.com\n" +
//                "game.163.com\n" +
//                "www.huawei.com\n" +
//                "www.cctv.com\n" +
//                "3\n" +
//                "www.huawei.com\n" +
//                "www.cctv.com\n" +
//                "www.huawei.com\n" +
//                "www.cctv.com\n" +
//                "www.huawei.com\n" +
//                "www.cctv.com\n" +
//                "www.huawei.com\n" +
//                "www.cctv.com\n" +
//                "www.huawei.com\n" +
//                "3";
//        calc(string);
//
//    }
}

@Data
class Group implements Comparable<Group> {
    private String website;
    private int websiteCnt;
    public Group(String website, int websiteCnt) {
        this.website = website;
        this.websiteCnt = websiteCnt;
    }


    @Override
    public int compareTo(Group o) {
        if (this.websiteCnt != o.websiteCnt) {
            return this.websiteCnt - o.websiteCnt;
        }else {
            return this.website.compareTo(o.website);
        }
    }
}
