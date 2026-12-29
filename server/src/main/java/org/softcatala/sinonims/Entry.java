package org.softcatala.sinonims;

import java.util.ArrayList;
import java.util.List;

class Entry {
  String id;
  List<Word> synonimWords;
  List<Word> antonymWords;
  String comment;
  String grammarCategory;

  public Entry(String[] g, List<Word> w) {
    this("", g, w);
  }

  public Entry(String id, String[] g, List<Word> w) {
    this.id = id;
    grammarCategory = g[0];
    comment = g[1];
    synonimWords = w;
    antonymWords = new ArrayList<>();
  }

  public Entry(String gc, String c, List<Word> w) {
    this("", gc, c, w, new ArrayList<>());
  }

  public Entry(String gc, String c, List<Word> w, List<Word> w2) {
    this("", gc, c, w, w2);
  }

  public Entry(String id, String gc, String c, List<Word> w, List<Word> w2) {
    this.id = id;
    grammarCategory = gc;
    comment = c;
    synonimWords = w;
    antonymWords = w2;
  }

  public Entry(String line) {
    String[] parts = line.split("\\|", -1);
    int offset;
    if (parts.length == 5) {
      id = parts[0];
      offset = 1;
    } else if (parts.length == 4) {
      // Compatibility with auxiliary files generated before identifiers existed.
      id = "";
      offset = 0;
    } else {
      throw new IllegalArgumentException("Invalid entry line: " + line);
    }
    grammarCategory = parts[offset];
    comment = parts[offset + 1];
    synonimWords = parseWords(parts[offset + 2]);
    antonymWords = parseWords(parts[offset + 3]);
  }

  private static List<Word> parseWords(String serialized) {
    List<Word> words = new ArrayList<>();
    if (serialized.length() > 2) {
      String content = serialized.substring(1, serialized.length() - 1);
      if (!content.isEmpty()) {
        for (String item : content.split(", ")) {
          words.add(new Word(item));
        }
      }
    }
    return words;
  }

  public String getId() {
    return id;
  }

  public String toString() {
    return id + "|" + grammarCategory + "|" + comment + "|" + synonimWords + "|" + antonymWords;
  }
}
