
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TaskCli {
    
    private static final String TASKS_FILE ="tasks.json";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");


    public static void main(String[] args) {
        if(args.length==0){
            printUsage();
        System.exit(1);
        }
    }


    private static void cmdAdd(String[] args){

        if(args.length<2 || args[1].isBlank()){
            System.out.println("Usage: task-cli add \"<descri[tion>\"");
            System.exit(1);

        }
        List<Map<String,String>> tasks=new loadTasks();
        int id= next(tasks);
        String now=now();
    }
    private static List<Map<String,String>> loadTasks(){
        Path path=Path.of(TASKS_FILE);
        if(!Files.exists(path)){
            return new ArrayList<>();
        }
        try {

            String content =Files.readString(path).trim();
            if(content.isEmpty() || content.equals("[]")) return new ArrayList<>();

            return parseJsonArray(content);
            
        } catch (Exception e) {
        }
        
    }



    private static List<Map<String , String>> parseJsonArray(String json){

        List<Map<String ,String>> result=new ArrayList<>();
        int start =json.indexOf('[');
        int end= json.lastIndexOf(']');
        if(start==-1 || end==-1)  return result;

        String inner = json.substring(start+1,end).trim();

        if(inner.isEmpty()) return result;

        int depth=0;
        int objStart=-1;
        for(int i=0;i<inner.length();i++){

            char c=inner.charAt(i);

            if(c=='{'){
                if(depth==0) objStart=i;
                depth++;
            }
            else if(c=='}'){

                depth--;
                if(depth==0 && objStart!=i-1){
                    String objStr=inner.substring(objStart,i+1);
                    result.add(parseJsonObject(objStr));

                }
            }
        }
    }


    private static Map<String,String> parseJsonObject(String obj){

        Map<String,String> map=new LinkedHashMap<>();

        String content =obj.substring(1,obj.length()-1).trim();

        int i=0;

        while(i<content.length()){

            int ks=content.indexOf('"',i);
            if(ks==-1) break;
            int ke=findClosingQuate(content,ks+1);
        }
    }
 }
