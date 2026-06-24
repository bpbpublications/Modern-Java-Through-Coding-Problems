package com.learning.java.chapter11.ModernFrameworkAndAI;

import dev.langchain4j.chain.ConversationalRetrievalChain;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

import dev.langchain4j.model.embedding.EmbeddingModel;

import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;

import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class FaqAssistantDemo {
	//private static final String OPENAI_API_KEY = System.getenv("OPENAI_API_KEY");
	//private static final String OPENAI_API_KEY = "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";
    
	private static final String OPENAI_API_KEY = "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";
	public static void main(String[] args) {

        // load FAQ document
        Document faqDoc = FileSystemDocumentLoader.loadDocument(Paths.get("faqs.txt"));
        

        // split into TextSegment(s) (for a small file one segment is fine)
        TextSegment segment = TextSegment.from(faqDoc.text());
        List<TextSegment> segments = List.of(segment);

        // create embedding model (OpenAI). Ensure OPENAI_API_KEY is set in your env.
        EmbeddingModel embeddingModel = OpenAiEmbeddingModel.builder()
                .apiKey(OPENAI_API_KEY)
                // .modelName("text-embedding-ada-002") // optional: specify model if you want
                .build();

        // in-memory embedding store
        EmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();

        // ingest segments into the embedding store (handles embedding generation + storage)
        EmbeddingStoreIngestor ingest = EmbeddingStoreIngestor.builder()
                .embeddingModel(embeddingModel)
                .embeddingStore(embeddingStore)
                .build();
        ingest.ingest(List.of(faqDoc)); // ingest accepts Documents and will split/segment if needed

        // build a content retriever backed by the embedding store
        EmbeddingStoreContentRetriever retriever = EmbeddingStoreContentRetriever.builder()
                .embeddingModel(embeddingModel)
                .embeddingStore(embeddingStore)
                .build();

        // Chat model for generation (OpenAI chat)
        ChatLanguageModel chatModel = OpenAiChatModel.withApiKey(System.getenv("OPENAI_API_KEY"));

        // Build conversational retrieval chain (RAG) with a small memory window
        ConversationalRetrievalChain chain = ConversationalRetrievalChain.builder()
                .chatMemory(MessageWindowChatMemory.withMaxMessages(5))
                .chatLanguageModel(chatModel) 
                .contentRetriever(retriever) 
                .build();

        // interactive console loop
        System.out.println("🤖 FAQ Assistant ready. Type your question (or 'exit'):");
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("\nYou: ");
                String question = scanner.nextLine();
                if (question.equalsIgnoreCase("exit")) break;

                String answer = chain.execute(question); // chain.execute(...) is usually available
                System.out.println("Bot: " + answer);
            }
        }
    }
}
