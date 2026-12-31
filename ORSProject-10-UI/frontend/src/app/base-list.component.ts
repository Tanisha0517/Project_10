import { Component, ElementRef, QueryList, ViewChildren } from "@angular/core";
import { BaseCtl } from "./base.component";
import { ServiceLocatorService } from "./service-locator.service";
import { ActivatedRoute } from "@angular/router";
import { HttpClient } from '@angular/common/http';

@Component({
    template: ''
})
export class BaseListCtl extends BaseCtl {

    @ViewChildren('checkboxes') checkboxes!: QueryList<ElementRef>;

    deleteRecordList: any[] = [];

    isMasterSel: boolean = false;

    constructor(endpoint: String, locator: ServiceLocatorService, route: ActivatedRoute, httpClient: HttpClient) {
        super(endpoint, locator, route, httpClient);
        this.route.queryParams.subscribe(params => {
            this.form.message = params['message'] || '';
            // this.form.error = !!this.form.message;

        });

    }

    override ngOnInit() {
        this.preload();
        this.search();
    }

    previous() {
        this.isMasterSel = false;
        this.form.pageNo--
        this.search();
    }

    next() {
        this.isMasterSel = false;
        this.form.pageNo++;
        this.search();
    }

    checkUncheckAll(event: any) {
        const checked = event.target.checked;
        this.checkboxes.forEach(cb => cb.nativeElement.checked = checked);
    }

    checklistUpdate() {
        const totalChecked = this.checkboxes.filter(cb => cb.nativeElement.checked).length;
        this.isMasterSel = totalChecked === this.form.list.length;
    }

    override deleteMany() {
        this.form.error = false;
        this.deleteRecordList = [];

        this.checkboxes.forEach(checkbox => {
            if (checkbox.nativeElement.checked) {
                this.deleteRecordList.push(checkbox.nativeElement.id);
            }
        });

        if (this.deleteRecordList.length > 0) {
            this.form.pageNo = 0;
            super.deleteMany(this.deleteRecordList + '?pageNo=' + this.form.pageNo);
        } else {
            this.form.error = true;
            this.form.message = "Select at least one record";
        }
        this.isMasterSel = false;
    }
}