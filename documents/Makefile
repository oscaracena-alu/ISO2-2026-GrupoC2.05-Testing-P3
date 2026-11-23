SHELL = /bin/bash

SOURCE  ?= ISO2-2026-GrupoC2.05-Testing-P3.tex
VERSION  = 0.1
NAME     = $(SOURCE:%.tex=%_v$(VERSION))


all:
	latexmk -pdf $(SOURCE) -jobname="$(NAME)"
	cp $(NAME).pdf $(SOURCE:%.tex=%.pdf)

install-deps:
	sudo apt install \
		latexmk \
		texlive-latex-recommended \
		texlive-latex-extra

.PHONY: clean
clean:
	$(RM) -f $(NAME).pdf *.toc *.out *.aux *.log *.fls *.fdb_latexmk *.synctex.gz
