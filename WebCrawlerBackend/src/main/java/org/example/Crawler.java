package org.example;


import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.HashSet;

public class Crawler {

    HashSet<String> urls=new HashSet<>();
    int MAX_DEPTH=2;
    Crawler(){

    }

    public void getPagesAndLinks(String url,int depth){
        try {
            if (urls.contains(url)) {
                return;
            }
            if (depth > MAX_DEPTH) {
                return;
            }
            urls.add(url);
            depth++;

            Document document = Jsoup.connect(url).timeout(5000).get();
            Indexer indexer=new Indexer(document,url);

            System.out.println(document.title());
            Elements availableLinks=document.select("a[href]");

            for(Element link:availableLinks){
                getPagesAndLinks(link.attr("abs:href"),depth);
            }

        }catch (Exception e){
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {

        Crawler crawler=new Crawler();
        crawler.getPagesAndLinks("https://www.tpointtech.com/",1);


    }
}