
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
import java.util.Map;

public static class SimpleTask {
    public Integer id;
    public String name;
    public String details;
    public HashSet<Integer> subTasks;

    public SimpleTask(Integer id, String name, String details, Set<Integer> subTasks ) {
        this.id = id;
        this.name = name;
        this.details = details;
        this.subTasks = new HashSet<>(subTasks);
    }

    public String toCSV(){
        return this.id + ";" + this.name + ";" + this.details + ";" + this.subTasks;
    }

}

public class WriteCSV {

    public static void createCsv(Path path) throws IOException {
        java.nio.file.Files.createFile(path);
    }

    public static String getParentDir(Path path) {
        String parent = String.valueOf(path.getParent());
        return parent;
    }

    public static void createCsvAlt(Path path) throws IOException {
        File file = new File(path.toUri());
        file.createNewFile();
    }

//    public static void writeListToCsv(Path path) throws IOException{
//        List<String> listToWrite = List.of("Name1","Name2","Name3");
//        BufferedWriter w = Files.newBufferedWriter(path, StandardCharsets.UTF_8,StandardOpenOption.APPEND);
//        listToWrite.stream()
//                .map(n -> w.write(n));
    }



    public static void main() throws IOException {
       Path path = Path.of("D:\\JAVA_Projects\\java_course\\MiniTasks\\src\\CSVTrainer");
       Path filePath =  Path.of("D:\\JAVA_Projects\\java_course\\MiniTasks\\src\\CSVTrainer\\testCSV.csv");

        //getting the parent path
        System.out.println(WriteCSV.getParentDir(filePath));

        //creating file
        //try {
        //    createCsv(filePath);
        //}
        //catch (IOException e) {
        //    System.out.println(e.getMessage());
        //}

        //creating file alternative way
        try {
            WriteCSV.createCsvAlt(filePath);
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }

        //writting to a file with a List
        List<String> listToWrite = List.of("Name1","Name2","Name3");
        BufferedWriter w = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8,StandardOpenOption.APPEND);
        listToWrite.stream()
                        .forEach(line -> {
                            try { w.write(line);
                                  w.newLine(); }
                            catch (IOException e) {
                                throw new UncheckedIOException(e);
                            }});
        w.close();

        //writting to a file with a HashMap
        Map<Integer, SimpleTask> simpleTasks = new HashMap<>();
        simpleTasks.put(1,new SimpleTask(1,"Name1", "Details1", Set.of(1,2,4)));
        simpleTasks.put(2,new SimpleTask(2,"Name2", "Details2", Set.of(5,6,7)));
        simpleTasks.put(3,new SimpleTask(3,"Name3", "Details3", Set.of(2,4)));

        Map<Integer, SimpleTask> historyTasks = new HashMap<>();
        historyTasks.put(1,new SimpleTask(1,"Name1", "Details1", Set.of(8,9,10)));
        historyTasks.put(2,new SimpleTask(2,"Name2", "Details2", Set.of(11,13,113)));
        historyTasks.put(3,new SimpleTask(3,"Name3", "Details3", Set.of(33,34)));

        BufferedWriter wr = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING);
        simpleTasks.values().stream()
                .forEach(task -> {
                    try {
                          wr.write(task.toCSV());
                          wr.newLine();
                        }
                    catch (IOException e) {
                        throw new UncheckedIOException(e);
                    }});
        wr.newLine();
        historyTasks.values().stream()
                .forEach(task -> {
                    try {
                        wr.write(task.toCSV());
                        wr.newLine();
                    }
                    catch (IOException e) {
                        throw new UncheckedIOException(e);
                    }});
        wr.close();

        //read all lines and create List of simpletasks and history
        //List<String> lines = Files.readAllLines(filePath,StandardCharsets.UTF_8);
        List<String> listHist = Files.lines(filePath,StandardCharsets.UTF_8)
                .dropWhile(s -> !s.isBlank())
                .skip(1)
                .toList();

        List<String> listSt = Files.lines(filePath,StandardCharsets.UTF_8)
                .takeWhile(s -> !s.isBlank())
                .toList();
        //System.out.println(lines);
        System.out.println(listHist);
        System.out.println(listSt);


        //reading and creating new simpleTask
        Map<Integer, SimpleTask> simpleTasksReaded = new HashMap<>();
        for (String l : listSt) {
                String[] parts = l.split(";", -1);
                Integer idr = Integer.parseInt(parts[0].trim());
                String namer = parts[1].trim();
                String detailr = parts[2].trim();
                Set<Integer> nums = Arrays.stream(parts[3].split(",", -1))
                        .map(n -> n.replaceAll("[\\[\\]]", "").trim())
                        .map(Integer::parseInt)
                        .collect(Collectors.toSet());
                simpleTasksReaded.put(idr, new SimpleTask(idr, namer, detailr, nums));
       }

        System.out.println(simpleTasksReaded.values());


}
