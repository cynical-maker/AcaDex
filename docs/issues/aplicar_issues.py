#!/usr/bin/env python3
"""Aplica los issues corregidos de docs/issues/actualizados.md en GitHub.

Uso:
    python3 docs/issues/aplicar_issues.py            # revision en seco (no toca nada)
    GITHUB_TOKEN=tu_token python3 docs/issues/aplicar_issues.py   # aplica de verdad

El token necesita permiso de escritura en el repo (issues: write).
Repo por defecto: cynical-maker/AcaDex (cambia REPO si hace falta).
"""
import json
import os
import re
import sys
import urllib.request

REPO = os.environ.get("GITHUB_REPO", "cynical-maker/AcaDex")
BASE = "https://api.github.com"


def parsear(ruta_md):
    texto = open(ruta_md, encoding="utf-8").read()
    bloques = re.findall(
        r"## #(\d+) ([^\n]+)\nLabels: ([^\n]+)\n\n```markdown\n(.*?)```",
        texto, flags=re.S,
    )
    issues = []
    for numero, titulo, labels, cuerpo in bloques:
        issues.append({
            "numero": int(numero),
            "titulo": titulo.strip(),
            "labels": [l.strip() for l in labels.split(",")],
            "body": cuerpo.strip() + "\n",
        })
    return issues


def main():
    ruta = os.path.join(os.path.dirname(__file__), "actualizados.md")
    issues = parsear(ruta)
    print(f"Issues a actualizar: {len(issues)} (esperados 25)")
    for i in issues:
        print(f" #{i['numero']:<3} {i['titulo']}  [{', '.join(i['labels'])}]")

    token = os.environ.get("GITHUB_TOKEN")
    if not token:
        print("\nSin GITHUB_TOKEN: revision en seco, no se modifico nada en GitHub.")
        return 0

    for i in issues:
        datos = json.dumps({
            "title": i["titulo"], "body": i["body"], "labels": i["labels"],
        }).encode()
        req = urllib.request.Request(
            f"{BASE}/repos/{REPO}/issues/{i['numero']}",
            data=datos, method="PATCH",
            headers={
                "Accept": "application/vnd.github+json",
                "Authorization": f"Bearer {token}",
                "Content-Type": "application/json",
            },
        )
        with urllib.request.urlopen(req) as resp:
            print(f"OK #{i['numero']} -> {resp.status}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
