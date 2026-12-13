package com.kushwahatech.springai.service;

import com.kushwahatech.springai.entity.Tut;

public interface ChatService {

    String chat(String query);
    String chatTemplate(String query);
    Tut chat6(String query);
}
