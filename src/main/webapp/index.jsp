<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ page import="java.util.List, modele.depense" %>
<%!
    private static String esc(Object o) {
        if (o == null) return "";
        return o.toString().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
    private static final String[] CATEGORIES = {"Alimentation", "Transport", "Logement", "Loisirs", "Santé", "Autre"};
%>
<%
    // Data is prepared by the servlets; opening index.jsp directly goes through /liste.
    @SuppressWarnings("unchecked")
    List<depense> depenses = (List<depense>) request.getAttribute("depenses");
    if (depenses == null) {
        response.sendRedirect(request.getContextPath() + "/liste");
        return;
    }
    Double total = (Double) request.getAttribute("total");
    String filtre = (String) request.getAttribute("categorie");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="https://fonts.googleapis.com/css?family=Open+Sans:100,300,400,600" rel="stylesheet" type="text/css">
        <link href="https://code.ionicframework.com/ionicons/2.0.1/css/ionicons.min.css" rel="stylesheet" type="text/css">
        <link type="text/css" rel="stylesheet" href="<%= ctx %>/style.css">
        <title>Gestion des dépenses</title>
    </head>
    <body>

        <div class="top">
            <div class="budget">
                <div class="budget__title">
                    Dépenses — <span class="budget__title--month" id="month"></span>
                    <% if (filtre != null && !filtre.isBlank()) { %> (<%= esc(filtre) %>)<% } %>
                </div>

                <div class="budget__value">- <%= String.format("%,.2f", total == null ? 0.0 : total) %></div>

                <div class="budget__expenses clearfix">
                    <div class="budget__expenses--text">Nombre de dépenses</div>
                    <div class="right clearfix">
                        <div class="budget__expenses--value"><%= depenses.size() %></div>
                    </div>
                </div>
            </div>
        </div>

        <div class="bottom">
            <div class="add">
                <form class="add__container" action="<%= ctx %>/ajouter" method="post">
                    <input type="date" name="date" class="add__description" required>
                    <input type="text" name="description" class="add__description" placeholder="Description" required>
                    <input type="number" name="montant" class="add__value" placeholder="Montant" step="0.01" min="0.01" required>
                    <select name="categorie" class="add__type">
                        <% for (String c : CATEGORIES) { %><option value="<%= esc(c) %>"><%= esc(c) %></option><% } %>
                    </select>
                    <button type="submit" class="add__btn" title="Ajouter"><i class="ion-ios-checkmark-outline"></i></button>
                </form>
            </div>

            <div class="add">
                <form class="add__container" action="<%= ctx %>/filtrer" method="get">
                    <select name="categorie" class="add__type">
                        <option value="">Toutes les catégories</option>
                        <% for (String c : CATEGORIES) { %>
                        <option value="<%= esc(c) %>" <%= c.equalsIgnoreCase(filtre) ? "selected" : "" %>><%= esc(c) %></option>
                        <% } %>
                    </select>
                    <button type="submit" class="add__btn" title="Filtrer"><i class="ion-ios-search"></i></button>
                </form>
            </div>

            <div class="container clearfix">
                <div class="expenses">
                    <h2 class="expenses__title">Dépenses</h2>

                    <div class="expenses__list">
                        <% if (depenses.isEmpty()) { %>
                        <div class="item clearfix"><div class="item__description">Aucune dépense pour le moment.</div></div>
                        <% } %>
                        <% for (depense d : depenses) { %>
                        <div class="item clearfix">
                            <div class="item__description">
                                <%= esc(d.getDescription()) %>
                                <small>— <%= esc(d.getCategorie()) %>, <%= esc(d.getDate()) %></small>
                            </div>
                            <div class="right clearfix">
                                <div class="item__value">- <%= String.format("%,.2f", d.getMontant()) %></div>
                                <div class="item__delete">
                                    <a class="item__delete--btn btn-supprimer" href="<%= ctx %>/supprimer?id=<%= d.getId() %>" title="Supprimer"><i class="ion-ios-close-outline"></i></a>
                                </div>
                            </div>
                        </div>
                        <% } %>
                    </div>
                </div>
            </div>
        </div>

        <script src="<%= ctx %>/app.js"></script>
    </body>
</html>
