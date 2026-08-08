#!/usr/bin/env python3
"""Assemble chapter HTML files into the single textbook file.

Idempotent: works on both a fresh skeleton (with <div id="content"></div>
placeholder) and an already-filled java-textbook.html.
"""
parts = [
    "part1-intro.html",
    "ch1.html", "ch2.html", "ch3.html", "ch4.html", "ch5.html",
    "ch6.html", "ch7.html", "ch8.html",
    "part2-intro.html",
    "ch9.html", "ch10.html", "ch11.html", "ch12.html",
    "ch13.html", "ch14.html", "ch15.html", "ch16.html",
    "part3-intro.html",
    "ch17.html", "ch18.html",
    "master1.html", "master2.html",
]
content = ""
for p in parts:
    with open(p, "r", encoding="utf-8") as f:
        content += f.read() + "\n"

with open("java-textbook.html", "r", encoding="utf-8") as f:
    html = f.read()

placeholder = '<div id="content"></div>'
if placeholder in html:
    html = html.replace(placeholder, '<div id="content">\n' + content + '\n</div>')
else:
    idx = html.index('<div id="content">')
    head = html[:idx]
    # head has net 1 open div (#main); content div needs its own close
    tail = "</div>\n\n</body>\n</html>\n"
    html = head + '<div id="content">\n' + content + '\n</div>\n\n' + tail

with open("java-textbook.html", "w", encoding="utf-8") as f:
    f.write(html)

print("Assembled. Final size:", len(html), "bytes")
