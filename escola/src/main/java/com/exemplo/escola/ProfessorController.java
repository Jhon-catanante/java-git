package com.exemplo.escola;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
public class ProfessorController {

    private List<Professor> professores = new ArrayList<>();

    @GetMapping("/professor")
    public String exibir() {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Professores</title>");
        html.append("<style>");
        html.append("body { background-color: #1e1e1e; color: #f0f0f0; font-family: Arial, sans-serif; padding: 40px; }");
        html.append("h1 { color: #bb86fc; }");
        html.append("h2 { color: #03dac6; margin-top: 40px; }");
        html.append("input { background: #2d2d2d; color: #f0f0f0; border: 1px solid #555; padding: 10px; margin: 5px; border-radius: 6px; }");
        html.append("button { background: #bb86fc; color: #000; border: none; padding: 10px 20px; margin: 5px; border-radius: 6px; cursor: pointer; font-weight: bold; }");
        html.append("button:hover { background: #a060f0; }");
        html.append("table { border-collapse: collapse; width: 100%; margin-top: 20px; }");
        html.append("th { background: #bb86fc; color: #000; padding: 10px; text-align: left; }");
        html.append("td { padding: 10px; border-bottom: 1px solid #444; }");
        html.append("tr:hover { background: #2d2d2d; }");
        html.append("</style></head><body>");
        html.append("<h1>Cadastre um novo Professor</h1>");
        html.append("<form action='/professor' method='post'>");
        html.append("<input type='text' name='nome' placeholder='Nome' required/>");
        html.append("<input type='text' name='email' placeholder='Email' required/>");
        html.append("<input type='text' name='disciplina' placeholder='Disciplina' required/>");
        html.append("<input type='number' name='idade' placeholder='Idade' required/>");
        html.append("<button type='submit'>Adicionar Professor</button>");
        html.append("</form>");
        html.append("<h2>Professores Cadastrados</h2>");
        html.append("<table><tr><th>Nome</th><th>Email</th><th>Disciplina</th><th>Idade</th></tr>");
        for (Professor p : professores) {
            html.append("<tr>");
            html.append("<td>" + p.getNome() + "</td>");
            html.append("<td>" + p.getEmail() + "</td>");
            html.append("<td>" + p.getDisciplina() + "</td>");
            html.append("<td>" + p.getIdade() + "</td>");
            html.append("</tr>");
        }
        html.append("</table></body></html>");
        return html.toString();
    }

    @PostMapping("/professor")
    public String cadastrar(
        @RequestParam String nome,
        @RequestParam String email,
        @RequestParam String disciplina,
        @RequestParam int idade
    ) {
        Professor p = new Professor(nome, email, disciplina, idade);
        professores.add(p);
        return exibir();
    }
}